package com.avides.springboot.springtainer.example.contextleak;

/**
 * JVM-wide state so later {@code ContextLeakScenario*IT} classes can assert against what an earlier one observed.
 * These classes are deliberately order-dependent (see the explicit alphabetical {@code runOrder} in pom.xml), each
 * proving a different facet of the "bounded test-context cache evicts stale contexts, which cleanly stops their
 * container" behavior.
 */
final class SharedTestState
{
    static volatile String scenario1MysqlContainerId;

    static volatile String scenario2MysqlContainerId;

    private SharedTestState()
    {
    }
}
