package org.nemach.garmintest.dynamodb;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import org.testng.annotations.Test;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;

@Test
public class SimpleDynamoDBTest {

	@Test(enabled=false)
	public void ConnectTest() {
		
		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
				.build();

		DynamoDBMapper mapper = new DynamoDBMapper(client);

		CatalogItem item = new CatalogItem();
		item.setId(102);
		item.setTitle("Book 102 Title");
		item.setISBN("222-2222222222");
		item.setBookAuthors(new HashSet<String>(Arrays.asList("Author 1", "Author 2")));
		item.setSomeProp("Test");

		mapper.save(item);
		
		CatalogItem partitionKey = new CatalogItem();

		partitionKey.setId(102);
		DynamoDBQueryExpression<CatalogItem> queryExpression = new DynamoDBQueryExpression<CatalogItem>()
		    .withHashKeyValues(partitionKey);

		List<CatalogItem> itemList = mapper.query(CatalogItem.class, queryExpression);

		for (int i = 0; i < itemList.size(); i++) {
		    System.out.println(itemList.get(i).getTitle());
		    System.out.println(itemList.get(i).getBookAuthors());
		}
	}
	
}
