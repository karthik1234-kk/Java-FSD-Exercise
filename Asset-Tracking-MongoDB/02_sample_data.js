// Optional sample data. Run after 01_database_setup.js.
// Password values are placeholders; replace with real bcrypt hashes in the application.
use asset_tracking_db;

const adminId = ObjectId("656000000000000000000001");
const userId = ObjectId("656000000000000000000002");
const laptopId = ObjectId("656000000000000000000101");

db.users.insertMany([
 {_id:adminId,name:"System Admin",email:"admin@example.com",passwordHash:"<bcrypt-hash>",role:"ADMIN",createdAt:new Date()},
 {_id:userId,name:"Demo User",email:"user@example.com",passwordHash:"<bcrypt-hash>",role:"USER",createdAt:new Date()}
]);

db.assets.insertOne({_id:laptopId,assetName:"Dell Laptop",type:"LAPTOP",status:"AVAILABLE",createdAt:new Date(),updatedAt:new Date()});

print("Sample records inserted.");
