package com.fintech.financials.dto

data class MonthlyFinancialData(
	val monthKey: String,
	val totalTurnover: Double?,
	val totalTransactions: Long?,
	val totalIncome: Double?,
	val totalOutgoing: Double?,
	val utilitiesPayment: Double?,
	val p2pIncome: Double?,
	val b2pG2pIncome: Double?,
	val p2bP2gOutgoing: Double?
)

data class CustomerFinancialsResponse(
	val status: String,
	val msisdn: String,
	val data: List<MonthlyFinancialData>
)

data class ErrorResponse(
	val status: String = "ERROR",
	val errorCode: String,
	val message: String
)
