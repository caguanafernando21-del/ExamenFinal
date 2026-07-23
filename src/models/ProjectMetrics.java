package models;

public class ProjectMetrics {
    private double estimatedHours;
    private int teamSize;
    private int completedTask;
    private int pendingTask;
    
    public ProjectMetrics(double estimatedHours, int teamSize, int completedTask, int pendingTask) {
      this.estimatedHours = estimatedHours;
      this.teamSize = teamSize;
      this.completedTask = completedTask;
      this.pendingTask = pendingTask;
    }
    public ProjectMetrics() {
    }
    public double getEstimatedHours() {
      return estimatedHours;
    }
    public void setEstimatedHours(double estimatedHours) {
      this.estimatedHours = estimatedHours;
    }
    public int getTeamSize() {
      return teamSize;
    }
    public void setTeamSize(int teamSize) {
      this.teamSize = teamSize;
    }
    public int getCompletedTask() {
      return completedTask;
    }
    public void setCompletedTask(int completedTask) {
      this.completedTask = completedTask;
    }
    public int getPendingTask() {
      return pendingTask;
    }
    public void setPendingTask(int pendingTask) {
      this.pendingTask = pendingTask;
    }
    @Override
    public String toString() {
      return "ProjectMetrics [estimatedHours=" + estimatedHours + ", teamSize=" + teamSize + ", completedTask="
          + completedTask + ", pendingTask=" + pendingTask + "]";
    }

    public double getWorkload(){
        return estimatedHours * teamSize;
    }
}
