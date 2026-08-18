package com.fintech.financials.security

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

/**
 * Simple shared-secret authentication for the 3PP consumer.
 * Expects header:  x-api-key: <the configured key>
 *
 * This is the fast-to-ship option. If/when the 3PP integration needs to
 * scale to multiple consumers with individually revocable credentials,
 * swap this for OAuth2 Client Credentials (Spring's
 * spring-boot-starter-oauth2-resource-server against an auth server such
 * as Keycloak) — the controller/service layers don't need to change.
 */
class ApiKeyAuthFilter(
	private val configuredApiKey: String
) : OncePerRequestFilter() {

	companion object {
		const val HEADER_NAME = "x-api-key"
	}

	override fun doFilterInternal(
		request: HttpServletRequest,
		response: HttpServletResponse,
		filterChain: FilterChain
	) {
		val providedKey = request.getHeader(HEADER_NAME)

		if (providedKey != null && providedKey == configuredApiKey) {
			val authentication = UsernamePasswordAuthenticationToken(
				"3pp-client", null, emptyList()
			)
			SecurityContextHolder.getContext().authentication = authentication
			filterChain.doFilter(request, response)
		} else {
			response.status = HttpServletResponse.SC_UNAUTHORIZED
			response.contentType = "application/json"
			response.writer.write(
				"""{"status":"ERROR","errorCode":"UNAUTHORIZED","message":"Missing or invalid $HEADER_NAME header"}"""
			)
		}
	}
}
