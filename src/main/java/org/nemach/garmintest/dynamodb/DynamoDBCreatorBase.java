package org.nemach.garmintest.dynamodb;

import java.util.List;

import org.nemach.garmintest.DBManager;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.DynamoDB;
import com.amazonaws.services.dynamodbv2.document.Table;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.ProvisionedThroughput;
import com.amazonaws.services.dynamodbv2.model.ResourceNotFoundException;

public abstract class DynamoDBCreatorBase implements DBManager {

	private DynamoDB dynamoDB;
	private String tableName;
	
	public DynamoDBCreatorBase(AmazonDynamoDB client, String tableName) {
		this.dynamoDB = new DynamoDB(client);
		this.tableName = tableName;
	}

	@Override
	public Boolean exists() {
        try {
        	dynamoDB.getTable(tableName).describe().getTableStatus();
        	return true;
        } catch (ResourceNotFoundException e) {
        	return false;
        }
	}
	
	@Override
	public Boolean drop() throws InterruptedException {
		if (exists()) {
			Table table = dynamoDB.getTable(tableName);
			table.delete();
			table.waitForDelete();
			return true;
		}
		return false;
	}
	
	@Override
	public void create() throws Exception {
		
		Table table = dynamoDB.createTable(tableName, getKeys(), getAttributes(), 
				new ProvisionedThroughput(10L, 10L));
		table.waitForActive();

	}

	protected abstract List<KeySchemaElement> getKeys();
	protected abstract List<AttributeDefinition> getAttributes();

}
