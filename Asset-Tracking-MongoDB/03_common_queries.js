use asset_tracking_db;

// View collections and records
show collections;
db.users.find({}, {passwordHash:0});
db.assets.find();
db.assets.find({status:"AVAILABLE"});
db.assetRequests.find({status:"PENDING"});
db.assignments.find({status:"ACTIVE"});

// Insert an asset request (replace IDs with actual IDs)
db.assetRequests.insertOne({
 userId:ObjectId("656000000000000000000002"),
 assetId:ObjectId("656000000000000000000101"),
 status:"PENDING",
 requestedAt:new Date()
});

// Update asset details
db.assets.updateOne(
 {_id:ObjectId("656000000000000000000101")},
 {$set:{assetName:"Dell Latitude Laptop",updatedAt:new Date()}}
);

// Count assets by status
db.assets.aggregate([{$group:{_id:"$status",total:{$sum:1}}}]);

// Assignment history with user and asset information
db.assignments.aggregate([
 {$lookup:{from:"users",localField:"userId",foreignField:"_id",as:"user"}},
 {$lookup:{from:"assets",localField:"assetId",foreignField:"_id",as:"asset"}},
 {$unwind:"$user"},{$unwind:"$asset"},
 {$project:{userName:"$user.name",assetName:"$asset.assetName",assignedAt:1,returnedAt:1,status:1}}
]);
