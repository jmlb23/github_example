package com.github.jmlb23.gitexample.data.api.oauth

import com.github.jmlb23.gitexample.BuildKonfig
import com.soywiz.krypto.encoding.base64
import com.soywiz.krypto.sha256
import io.ktor.client.HttpClient
import io.ktor.client.call.*
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.http.Url
import io.ktor.http.parametersOf
import io.ktor.util.*
import io.ktor.utils.io.charsets.Charsets
import io.ktor.utils.io.core.toByteArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.random.Random

internal class OauthImpl(
	private val httpClient: HttpClient
) : Oauth {
	private val verifier: String =
        Random.nextBytes(50)
			.base64
			.replace("=", "")
			.replace("/", "_")
			.replace("+", "-")



	private fun challenge(): String =
        verifier.toByteArray(Charsets.ISO_8859_1)
            .sha256()
            .base64
			.replace("=", "")
			.replace("/", "_")
			.replace("+", "-")

	private val state = Random.nextBytes(20)
		.joinToString("")
		.replace("=", "")
		.replace("/", "_")
		.replace("+", "-")


	private fun uri(): String =
		"${BuildKonfig.AUTH_URI}/?response_type=code&client_id=${BuildKonfig.CLIENT_ID}&redirect_uri=${BuildKonfig.REDIR_URI}&scope=api,notifications&code_challenge=${challenge()}&code_challenge_method=S256&state=$state"

	override fun getUrlLaunchFlow(): String =
		Url(uri()).toString()


	override suspend fun requestToken(
		code: String,
		state: String
	): String? {
		val response = JsonObject(
			httpClient.post(BuildKonfig.TOKEN_URI, {
				parameter("client_id", BuildKonfig.CLIENT_ID)
				parameter("client_secret", BuildKonfig.SECRET)
				parameter("code", code)
				parameter("redirect_uri", BuildKonfig.REDIR_URI)
				parameter("code_verifier", verifier)
			}).body()
		)
		println(response.toString())
		return if (state == this.state)
			response["access_token"]?.jsonPrimitive?.content.apply {
				if(this?.isEmpty() == true) throw IllegalArgumentException(response["error"]?.jsonPrimitive?.content)
			}
		else throw IllegalArgumentException("State not valid")
	}

}