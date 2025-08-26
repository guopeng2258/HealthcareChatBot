package com.perry.langchain4j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.perry.langchain4j.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;

/**
 *
 * @author perry
 * @description 
 * @date 2025/8/25 21:44
 */
@Mapper
public interface AppointmentMapper extends BaseMapper<Appointment> {
}
