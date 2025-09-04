/*
 * Kintsugi Java Transaction Creation Demo
 * This application demonstrates creating a transaction using the Kintsugi Tax Platform Java SDK
 * Following the official example: https://github.com/kintsugi-tax/kintsugi-tax-java-sdk/blob/main/docs/sdks/transactions/README.md#create
 */
package com.kintsugi.demo

import com.kintsugi.taxplatform.SDK
import com.kintsugi.taxplatform.models.components.*
import java.time.OffsetDateTime

fun main() {
    println("Starting Kintsugi Transaction Creation Demo...")
    
    try {
        // Initialize the Kintsugi SDK with authentication (following official example)
        // TODO: Replace these with your actual API credentials
        val apiKey = "your-api-key-here" // Replace with your Kintsugi API key
        val organizationId = "your-organization-id-here" // Replace with your organization ID
        
        val sdk = SDK.builder()
            .security(Security.builder()
                .apiKeyHeader(apiKey)
                .customHeader(organizationId)
                .build())
            .build()

        // Create the transaction request using exact fields from the official example
        val transactionRequest = TransactionPublicRequest.builder()
            .organizationId(organizationId)
            .externalId("REV-DEMO-001")
            .date(OffsetDateTime.parse("2025-09-04T00:00:00Z"))
            .totalAmount(99.0)
            .totalTaxAmountImported(6.75)
            .totalTaxAmountCalculated(6.75)
            .totalTaxLiabilityAmount(6.75)
            .taxableAmount(99.0)
            .taxRateImported(0.0681)
            .taxRateCalculated(0.0681)
            .addresses(java.util.List.of(
                TransactionAddressPublic.builder()
                    .type(AddressType.SHIP_TO)
                    .street1("333 N Main St")
                    .city("Cedar City")
                    .state("UT")
                    .postalCode("84721")
                    .country(CountryCodeEnum.US)
                    .build()))
            .transactionItems(java.util.List.of(
                TransactionItemBuilder.builder()
                    .organizationId(organizationId)
                    .date(OffsetDateTime.parse("2025-09-04T10:00:00Z"))
                    .externalProductId("DRE-001")
                    .product("Formal Dress")
                    .quantity(1.0)
                    .amount(99.0)
                    .taxAmountCalculated(6.75)
                    .taxAmountImported(6.75)
                    .taxRateImported(0.0681)
                    .taxRateCalculated(0.0681)
                    .taxableAmount(99.0)
                    .build()))
            .customer(CustomerBaseBase.builder()
                .organizationId(organizationId)
                .name("Demo Customer")
                .externalId("CUST-001")
                .build())
            .type(TransactionTypeEnum.SALE)
            .currency(CurrencyEnum.USD)
            .source(SourceEnum.API)
            .build()
        
        println("Creating transaction with external ID: REV-DEMO-001")
        
        // Make the API call (following official example pattern)
        val response = sdk.transactions().create()
            .request(transactionRequest)
            .call()
        
        // Handle the response
        if (response.transactionRead().isPresent) {
            val transaction = response.transactionRead().get()
            println("Transaction created successfully!")
            println("   Transaction ID: ${transaction.id()}")
            println("   External ID: ${transaction.externalId()}")
            if (transaction.status().isPresent) {
                println("   Status: ${transaction.status().get()}")
            }
            if (transaction.totalAmount().isPresent) {
                println("   Total Amount: $${transaction.totalAmount().get()}")
            }
        } else {
            println("Failed to create transaction")
            println("   Status Code: ${response.statusCode()}")
            println("   Content Type: ${response.contentType()}")
        }
        
    } catch (e: Exception) {
        println("Error creating transaction: ${e.message}")
        e.printStackTrace()
    }
    
    println("Demo completed!")
}
