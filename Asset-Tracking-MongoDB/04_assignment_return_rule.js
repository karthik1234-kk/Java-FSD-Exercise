// Demonstration of safe assignment.
// Multi-document transactions require a MongoDB replica set or supported sharded cluster.
use asset_tracking_db;

const assetId = ObjectId("656000000000000000000101");
const userId = ObjectId("656000000000000000000002");
const adminId = ObjectId("656000000000000000000001");

const session = db.getMongo().startSession();
const sdb = session.getDatabase("asset_tracking_db");

try {
 session.startTransaction();

 // Only an AVAILABLE asset can be changed to ASSIGNED.
 const result = sdb.assets.updateOne(
  {_id:assetId,status:"AVAILABLE"},
  {$set:{status:"ASSIGNED",updatedAt:new Date()}}
 );
 if (result.modifiedCount !== 1) {
  throw new Error("Asset is not available. Reassignment rejected.");
 }

 // Unique partial index prevents a second ACTIVE assignment for this asset.
 sdb.assignments.insertOne({
  assetId:assetId,userId:userId,assignedBy:adminId,
  assignedAt:new Date(),returnedAt:null,status:"ACTIVE"
 });

 session.commitTransaction();
 print("Assignment created.");
} catch (e) {
 session.abortTransaction();
 print("Assignment rejected: " + e.message);
} finally {
 session.endSession();
}

// Return flow must also run transactionally:
// 1. Change the matching ACTIVE assignment to RETURNED and set returnedAt.
// 2. Change the asset status from ASSIGNED to AVAILABLE.
// 3. Commit both changes together.
// The backend must verify that the logged-in USER owns this assignment.
