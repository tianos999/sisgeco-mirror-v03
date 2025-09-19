package pojo.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;

@Entity
@Table(name = "tb_scheduled_tasks_v01")
public class SesScheduledTask implements Serializable {
  
  public final static String STATUS_ENQUEUED = "ENQUEUED";
  public final static String STATUS_PROCESSING = "PROCESSING";
  public final static String STATUS_COMPLETED_WITH_ERRORS = "COMPLETED_WITH_ERRORS";
  public final static String STATUS_COMPLETED_SUCCESSFULLY = "COMPLETED_SUCCESSFULLY";
  
  @Id
  @Column(name = "id_scheduled_tasks")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idScheduledTasks;
  
  @Basic(optional = false)
  @Column(name = "name")
  private String name;
  
  @Basic(optional = false)
  @Column(name = "descripcion")
  private String descripcion;
  
  @Basic(optional = false)
  @Column(name = "status")
  private String status;
  
  @Basic(optional = true)
  @Column(name = "process_output")
  private String processOutput;
  
  @Basic(optional = false)
  @Column(name = "updated_at")
  @Temporal(TemporalType.TIMESTAMP)
  private Date updatedAt;
  
  @Basic(optional = false)
  @Column(name = "created_at")
  @Temporal(TemporalType.TIMESTAMP)
  private Date createdAt;

  public Long getIdScheduledTasks() {
    return idScheduledTasks;
  }

  public void setIdScheduledTasks(Long idScheduledTasks) {
    this.idScheduledTasks = idScheduledTasks;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public Date getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(Date updatedAt) {
    this.updatedAt = updatedAt;
  }

  public Date getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Date createdAt) {
    this.createdAt = createdAt;
  }

  public String getProcessOutput() {
    return processOutput;
  }

  public void setProcessOutput(String processOutput) {
    this.processOutput = processOutput;
  }
  
}
