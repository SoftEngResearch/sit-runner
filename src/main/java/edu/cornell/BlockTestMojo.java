package edu.cornell;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.ResolutionScope;

@Mojo(name = "btest", defaultPhase = LifecyclePhase.TEST, requiresDependencyResolution = ResolutionScope.TEST)
public class BlockTestMojo extends RunMojo {
    @Override
    public void execute() throws MojoExecutionException {
        blockTestOnly = true;
        inlineTestOnly = false;
        super.execute();
    }
}
