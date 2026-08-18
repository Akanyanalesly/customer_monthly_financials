package com.fintech.financials.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.IdClass
import jakarta.persistence.Id
import jakarta.persistence.Table

// NOTE: the table name contains a literal dot — "fintech.dm_customer_monthly_financials" —
// it is NOT database.table notation. It was created with backticks:
//   CREATE TABLE `fintech.dm_customer_monthly_financials` (...)
// so it must be referenced here exactly the same way.
@Entity
@Table(name = "`fintech.dm_customer_monthly_financials`")
@IdClass(CustomerFinancialId::class)
class CustomerMonthlyFinancial(

	@Id
	@Column(name = "month_key")
	val monthKey: String,

	@Id
	@Column(name = "msisdn")
	val msisdn: String,

	@Column(name = "total_turnover")
	val totalTurnover: Double?,

	@Column(name = "total_transactions")
	val totalTransactions: Long?,

	@Column(name = "total_income")
	val totalIncome: Double?,

	@Column(name = "total_outgoing")
	val totalOutgoing: Double?,

	@Column(name = "utilities_payment")
	val utilitiesPayment: Double?,

	@Column(name = "p2p_income")
	val p2pIncome: Double?,

	@Column(name = "b2p_g2p_income")
	val b2pG2pIncome: Double?,

	@Column(name = "p2b_p2g_outgoing")
	val p2bP2gOutgoing: Double?
) {
	// JPA requires a no-arg constructor
	protected constructor() : this("", "", null, null, null, null, null, null, null, null)
}
