package com.fintech.financials.entity

import java.io.Serializable

/**
 * Composite key for CustomerMonthlyFinancial.
 * The underlying table has no surrogate id — (month_key, msisdn) together
 * uniquely identify a row (one record per customer per month).
 */
data class CustomerFinancialId(
	val monthKey: String = "",
	val msisdn: String = ""
) : Serializable
