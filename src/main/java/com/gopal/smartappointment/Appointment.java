package com.gopal.smartappointment;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"offeringId","slot"})) public class Appointment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long offeringId; public String owner; public LocalDateTime slot; public String status="BOOKED"; public Instant checkedIn; }
