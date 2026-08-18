package com.fintech.financials.service

import com.fintech.financials.dto.CustomerFinancialsRequest
import com.fintech.financials.dto.CustomerFinancialsResponse
import com.fintech.financials.dto.MonthlyFinancialData
import com.fintech.financials.entity.CustomerMonthlyFinancial
import com.fintech.financials.exception.MsisdnNotFoundException
import com.fintech.financials.repository.CustomerMonthlyFinancialRepository
import org.springframework.stereotype.Service

@Service
class CustomerFinancialsService(
	private val repository: CustomerMonthlyFinancialRepository
) {

	fun getFinancials(request: CustomerFinancialsRequest): CustomerFinancialsResponse {
		val records: List<CustomerMonthlyFinancial> =
			if (request.monthKey != null) {
				repository.findByMsisdnAndMonthKey(request.msisdn, request.monthKey)
					?.let { listOf(it) }
					?: emptyList()
			} else {
				repository.findByMsisdn(request.msisdn)
			}

		if (records.isEmpty()) {
			throw MsisdnNotFoundException(request.msisdn)
		}

		return CustomerFinancialsResponse(
			status = "SUCCESS",
			msisdn = request.msisdn,
			data = records.map { it.toDto() }
		)
	}

	private fun CustomerMonthlyFinancial.toDto() = MonthlyFinancialData(
		monthKey = monthKey,
		totalTurnover = totalTurnover,
		totalTransactions = totalTransactions,
		totalIncome = totalIncome,
		totalOutgoing = totalOutgoing,
		utilitiesPayment = utilitiesPayment,
		p2pIncome = p2pIncome,
		b2pG2pIncome = b2pG2pIncome,
		p2bP2gOutgoing = p2bP2gOutgoing
	)
}
