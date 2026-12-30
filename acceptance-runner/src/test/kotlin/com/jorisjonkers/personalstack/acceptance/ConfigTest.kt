package com.jorisjonkers.personalstack.acceptance

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import java.io.ByteArrayInputStream

private const val CONFIGURED_INTERVAL_MS = 500L
private const val CONFIGURED_TIMEOUT_MS = 5_000L

private const val FULL_CONFIG_YAML = """
evaluationSetPath: ./evaluation-set.json
resultsDir: ./results
safety:
  allowedBankPrefix: eval-
availabilityPoll:
  intervalMs: 500
  timeoutMs: 5000
targets:
  hindsight:
    baseUrl: http://localhost:8888
    bank: eval-bank
    apiKeyEnv: HINDSIGHT_API_KEY
  basicMemory:
    baseUrl: http://localhost:8000
    project: eval-project
"""

class ConfigTest {
    private fun parse(yaml: String) = AcceptanceConfigLoader.parse(ByteArrayInputStream(yaml.toByteArray()))

    @Test
    fun `parses every section of a full config`() {
        val config = parse(FULL_CONFIG_YAML)
        assertThat(config.resultsDir).isEqualTo("./results")
        assertThat(config.safety.allowedBankPrefix).isEqualTo("eval-")
        assertThat(config.availabilityPoll.intervalMs).isEqualTo(CONFIGURED_INTERVAL_MS)
        assertThat(config.availabilityPoll.timeoutMs).isEqualTo(CONFIGURED_TIMEOUT_MS)
        assertThat(config.hindsight?.bank).isEqualTo("eval-bank")
        assertThat(config.hindsight?.apiKeyEnv).isEqualTo("HINDSIGHT_API_KEY")
        assertThat(config.basicMemory?.project).isEqualTo("eval-project")
    }

    @Test
    fun `defaults hindsight endpoints when the config omits them`() {
        val config = parse(FULL_CONFIG_YAML)
        assertThat(config.hindsight?.endpoints?.seed).isEqualTo("/v1/banks/{bank}/memories")
        assertThat(config.hindsight?.endpoints?.query).isEqualTo("/v1/banks/{bank}/query")
    }

    @Test
    fun `defaults safety and poll settings when the config omits them`() {
        val config =
            parse(
                """
                targets:
                  hindsight:
                    baseUrl: http://localhost:8888
                    bank: eval-bank
                """.trimIndent(),
            )
        assertThat(config.safety.allowedBankPrefix).isEqualTo("eval-")
        assertThat(config.availabilityPoll.intervalMs).isEqualTo(AvailabilityPollConfig.DEFAULT_INTERVAL_MS)
    }

    @Test
    fun `leaves a target absent from the config as null`() {
        val config = parse("resultsDir: ./results\n")
        assertThat(config.hindsight).isNull()
        assertThat(config.basicMemory).isNull()
    }

    @Test
    fun `rejects a hindsight target missing its bank`() {
        assertThatThrownBy {
            parse(
                """
                targets:
                  hindsight:
                    baseUrl: http://localhost:8888
                """.trimIndent(),
            )
        }.isInstanceOf(ConfigError::class.java).hasMessageContaining("bank")
    }

    @Test
    fun `rejects empty yaml`() {
        assertThatThrownBy { parse("") }.isInstanceOf(ConfigError::class.java)
    }

    @Test
    fun `missing config file is a ConfigError`() {
        assertThatThrownBy {
            AcceptanceConfigLoader.load(
                java.nio.file.Path
                    .of("/no/such/config.yaml"),
            )
        }.isInstanceOf(ConfigError::class.java)
    }
}
