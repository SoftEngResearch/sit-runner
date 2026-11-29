package edu.cornell;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.ResolutionScope;

@Mojo(name = "itest", defaultPhase = LifecyclePhase.TEST, requiresDependencyResolution = ResolutionScope.TEST)
public class InlineTestMojo extends RunMojo {
    @Override
    public void execute() throws MojoExecutionException {
        inlineTestOnly = true;
        blockTestOnly = false;
        super.execute();
    }
}
