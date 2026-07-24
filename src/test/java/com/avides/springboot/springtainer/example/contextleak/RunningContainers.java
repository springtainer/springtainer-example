package com.avides.springboot.springtainer.example.contextleak;

import java.util.List;
import java.util.stream.Collectors;

import com.avides.springboot.springtainer.common.Labels;
import com.avides.springboot.springtainer.common.util.DockerClients;
import com.avides.springboot.springtainer.common.util.IssuerUtil;
import com.github.dockerjava.api.model.Container;

/**
 * Queries Docker directly for the currently running springtainer-managed containers of a given service, scoped to
 * this JVM's issuer. Used by the {@code ContextLeakScenario*IT} classes to assert on container counts/identity
 * across genuinely distinct Spring contexts, independent of whatever Spring bean state those contexts expose.
 */
final class RunningContainers
{
    private RunningContainers()
    {
    }

    static List<String> idsForService(String service)
    {
        String issuer = IssuerUtil.getIssuer();

        return DockerClients.shared().listContainersCmd().exec().stream()
                .filter(container -> issuer.equals(container.getLabels().get(Labels.SPRINGTAINER_ISSUER)))
                .filter(container -> service.equals(container.getLabels().get(Labels.SPRINGTAINER_SERVICE)))
                .map(Container::getId)
                .collect(Collectors.toList());
    }
}
