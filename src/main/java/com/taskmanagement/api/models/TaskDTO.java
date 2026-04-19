package com.taskmanagement.api.models;
import java.util.Date;
import com.taskmanagement.api.models.TaskEnum.Priority;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private Date dueDate;
    private String status;

//    public TaskDTO() {}
//
//    public TaskDTO(Long id, String title, String description, Priority priority, Date dueDate) {
//        this.id = id;
//        this.title = title;
//        this.description = description;
//        this.priority = priority;
//        this.dueDate = dueDate;
//    }


//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getTitle() { return title; }
//    public void setTitle(String title) { this.title = title; }
//
//    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }
//
//    public Priority getPriority() { return priority; }
//    public void setPriority(Priority priority) { this.priority = priority; }
//
//    public Date getDueDate() { return dueDate; }
//    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
}
