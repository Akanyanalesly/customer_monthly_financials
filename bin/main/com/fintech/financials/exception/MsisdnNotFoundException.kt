package com.fintech.financials.exception

class MsisdnNotFoundException(msisdn: String) :
	RuntimeException("No financial records found for MSISDN: $msisdn")
