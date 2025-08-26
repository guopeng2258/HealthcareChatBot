package com.perry.langchain4j.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.perry.langchain4j.entity.Appointment;


/**
 * @author perry
 * @description
 * @date 2025/8/25 19:28
 */
public interface AppointmentService extends IService<Appointment> {
    Appointment getOne(Appointment appointment);
}
