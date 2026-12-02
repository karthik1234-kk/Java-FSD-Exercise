// Run in mongosh
use asset_tracking_db;

db.createCollection("users", {validator: {$jsonSchema: {bsonType:"object", required:["name","email","passwordHash","role","createdAt"], properties:{name:{bsonType:"string"},email:{bsonType:"string"},passwordHash:{bsonType:"string"},role:{enum:["USER","ADMIN"]},createdAt:{bsonType:"date"}}}}});
db.createCollection("assets", {validator: {$jsonSchema: {bsonType:"object", required:["assetName","type","status","createdAt"], properties:{assetName:{bsonType:"string"},type:{bsonType:"string"},status:{enum:["AVAILABLE","ASSIGNED","MAINTENANCE"]},createdAt:{bsonType:"date"},updatedAt:{bsonType:"date"}}}}});
db.createCollection("assetRequests", {validator: {$jsonSchema: {bsonType:"object", required:["userId","assetId","status","requestedAt"], properties:{userId:{bsonType:"objectId"},assetId:{bsonType:"objectId"},status:{enum:["PENDING","APPROVED","REJECTED","CANCELLED"]},requestedAt:{bsonType:"date"}}}}});
db.createCollection("assignments", {validator: {$jsonSchema: {bsonType:"object", required:["assetId","userId","assignedBy","assignedAt","status"], properties:{assetId:{bsonType:"objectId"},userId:{bsonType:"objectId"},assignedBy:{bsonType:"objectId"},assignedAt:{bsonType:"date"},returnedAt:{bsonType:["date","null"]},status:{enum:["ACTIVE","RETURNED"]}}}}});

db.users.createIndex({email:1},{unique:true});
db.assets.createIndex({status:1});
db.assetRequests.createIndex({userId:1,requestedAt:-1});
db.assetRequests.createIndex({assetId:1,status:1});
db.assignments.createIndex({userId:1,status:1});
// Critical: one active assignment per asset.
db.assignments.createIndex({assetId:1},{unique:true,partialFilterExpression:{status:"ACTIVE"}});

print("asset_tracking_db collections and indexes created.");
