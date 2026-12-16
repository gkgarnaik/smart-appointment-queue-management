package com.gopal.smartappointment;
import org.springframework.data.jpa.repository.*; import java.util.*;
interface Accounts extends JpaRepository<Account,Long>{ Optional<Account> findByEmail(String email); }
interface Offerings extends JpaRepository<Offering,Long>{ List<Offering> findByActiveTrue(); }
interface Appointments extends JpaRepository<Appointment,Long>{ List<Appointment> findByOwnerOrderBySlotAsc(String owner); List<Appointment> findByStatusOrderByCheckedInAscIdAsc(String status); }
