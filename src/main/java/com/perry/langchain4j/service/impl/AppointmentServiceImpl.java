package com.perry.langchain4j.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.perry.langchain4j.entity.Appointment;
import com.perry.langchain4j.mapper.AppointmentMapper;
import com.perry.langchain4j.service.AppointmentService;
import org.springframework.stereotype.Service;


/**
 * @author perry
 * @description
 * @date 2025/8/25 19:29
 */
@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {


    // 查询订单是否存在
    @Override
    public Appointment getOne(Appointment appointment) {
        LambdaQueryWrapper<Appointment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Appointment::getUsername, appointment.getUsername())
                .eq(Appointment::getIdCard, appointment.getIdCard())
                .eq(Appointment::getDepartment, appointment.getDepartment())
                .eq(Appointment::getDate, appointment.getDate())
                .eq(Appointment::getTime, appointment.getTime());
//                .eq(Appointment::getDoctorName, appointment.getDoctorName());

        Appointment appointmentDB = this.getOne(queryWrapper);
        return appointmentDB;
    }
}
