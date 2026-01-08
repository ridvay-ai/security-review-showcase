import * as mongo from 'mongodb';

export class NoSqlInjection {
    public async findUser(db: mongo.Db, userInput: any) {
        // VULNERABILITY: NoSQL Injection if userInput is something like { "$ne": null }
        return await db.collection('users').findOne({
            username: userInput
        });
    }
}
