package edu.course.lab04;

import java.util.Objects;

public final class IssueId {
    private final String projectCode;
    private final int issueNumber;

    public IssueId(String projectCode, int issueNumber) {
        if (projectCode == null) {
            throw new IllegalArgumentException("Project code cannot be null");
        }
        this.projectCode = projectCode;
        this.issueNumber = issueNumber;
    }

    public String getProjectCode() { return projectCode; }
    public int getIssueNumber() { return issueNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IssueId issueId = (IssueId) o;
        return issueNumber == issueId.issueNumber && Objects.equals(projectCode, issueId.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, issueNumber);
    }
}