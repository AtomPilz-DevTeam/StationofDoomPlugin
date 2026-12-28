package de.j.stationofdoom.main;

import io.papermc.paper.plugin.loader.PluginClasspathBuilder;
import io.papermc.paper.plugin.loader.PluginLoader;
import io.papermc.paper.plugin.loader.library.impl.MavenLibraryResolver;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.eclipse.aether.graph.Dependency;
import org.eclipse.aether.repository.RemoteRepository;

public final class RuntimeLibraries implements PluginLoader {
    @Override
    public void classloader(PluginClasspathBuilder classpathBuilder) {
        MavenLibraryResolver resolver = new MavenLibraryResolver();
        resolver.addRepository(new RemoteRepository.Builder(
                "central", "default", MavenLibraryResolver.MAVEN_CENTRAL_DEFAULT_MIRROR
        ).build());

        resolver.addDependency(new Dependency(new DefaultArtifact("com.google.code.gson:gson:2.15.0"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("club.minnced:discord-webhooks:0.8.4"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("org.postgresql:postgresql:42.7.15"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("de.chojo.sadu:sadu-postgresql:2.4.2"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("de.chojo.sadu:sadu-datasource:2.4.2"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("de.chojo.sadu:sadu-queries:2.4.2"), null));
        resolver.addDependency(new Dependency(new DefaultArtifact("com.zaxxer:HikariCP:7.1.0"), null));

        classpathBuilder.addLibrary(resolver);
    }
}
