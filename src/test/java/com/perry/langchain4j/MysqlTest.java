package com.perry.langchain4j;

import com.perry.langchain4j.entity.Appointment;
import com.perry.langchain4j.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author perry
 * @description
 * @date 2025/8/25 19:42
 */
@SpringBootTest
public class MysqlTest {

    @Autowired
    private AppointmentService appointmentService;

    @Test
    void testGetOne() {
        Appointment appointment = new Appointment();
        appointment.setUsername("张三");
        appointment.setIdCard("123456789012345678");
        appointment.setDepartment("内科");
        appointment.setDate("2025-08-25");
        appointment.setTime("上午");

        appointmentService.getOne(appointment);
        System.out.println( appointment);
     }

     @Test
     void testInsert() {
         Appointment appointment = new Appointment();
         appointment.setUsername("张三");
         appointment.setIdCard("123456789012345678");
         appointment.setDepartment("内科");
         appointment.setDate("2025-08-25");
         appointment.setTime("上午");
         appointment.setDoctorName("张医生");

         appointmentService.save(appointment);

     }

     @Test
      void testDelete() {
         appointmentService.removeById(1L);
     }
}
