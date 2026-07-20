package com.avides.springboot.springtainer.example.contextleak;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Same effective configuration as {@link ContextLeakScenario1AIT} ({@code context-leak.scenario=A} again) - but
 * scenario 1's cache entry was already evicted (and its context closed) when scenario 2 ran, so Spring has no memory
 * of it anymore: this is a genuine cache miss, not a reuse. It must get an entirely NEW container, never the one
 * scenario 1 originally started (which is long gone) and never scenario 2's either (evicted in turn by this one).
 * <p>
 * This is the core proof the whole suite is here for: revisiting an identical configuration after it fell out of a
 * bounded cache always yields a fresh, empty container - never a resurrected or shared one.
 */
@SpringBootTest(classes = MinimalMysqlAndMockserverConfig.class, properties = "context-leak.scenario=A")
class ContextLeakScenario3ARevisitedIT
{
    @Test
    void revisitingAnEvictedConfigurationStartsACompletelyFreshContainer()
    {
        var mysqlIds = RunningContainers.idsForService("mysql");

        assertThat(mysqlIds)
                .as("must be a brand new container: neither scenario 1's original nor scenario 2's, both already stopped")
                .hasSize(1)
                .doesNotContain(SharedTestState.scenario1MysqlContainerId, SharedTestState.scenario2MysqlContainerId);
    }
}
