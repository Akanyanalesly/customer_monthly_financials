package com.fintech.financials.repository

import com.fintech.financials.entity.CustomerFinancialId
import com.fintech.financials.entity.CustomerMonthlyFinancial
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CustomerMonthlyFinancialRepository :
	JpaRepository<CustomerMonthlyFinancial, CustomerFinancialId> {

	fun findByMsisdn(msisdn: String): List<CustomerMonthlyFinancial>

	fun findByMsisdnAndMonthKey(msisdn: String, monthKey: String): CustomerMonthlyFinancial?
}
