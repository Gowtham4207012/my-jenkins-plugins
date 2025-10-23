package com.devops.plugins.notifications;

import hudson.Launcher;
import hudson.model.AbstractBuild;
import hudson.model.AbstractProject;
import hudson.model.BuildListener;
import hudson.tasks.BuildStepDescriptor;
import hudson.tasks.Notifier;
import hudson.tasks.Publisher;
import org.kohsuke.stapler.DataBoundConstructor;
import hudson.Extension;

public class JiraIntegration extends Notifier {

    private final String jiraUrl;

    @DataBoundConstructor
    public JiraIntegration(String jiraUrl) {
        this.jiraUrl = jiraUrl;
    }

    public String getJiraUrl() {
        return jiraUrl;
    }

    @Override
    public boolean perform(AbstractBuild<?, ?> build, Launcher launcher, BuildListener listener) {
        listener.getLogger().println("Posting build info to Jira at " + jiraUrl);
        // implement actual Jira update here
        return true;
    }

    @Extension
    public static final class DescriptorImpl extends BuildStepDescriptor<Publisher> {

        @Override
        public boolean isApplicable(Class<? extends AbstractProject> jobType) {
            return true;
        }

        @Override
        public String getDisplayName() {
            return "Jira Integration";
        }
    }
}
