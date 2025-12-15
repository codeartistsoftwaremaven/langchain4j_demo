package com.itheima.consultant2.mapper;

import com.itheima.consultant2.pojo.Reservation;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ReservationMapper {

    //1.添加预约信息
    @Insert("insert into volunteer.reservation(name,gender,phone,communication_time,province,estimated_score) " +
            "values(#{name},#{gender},#{phone},#{communicationTime},#{province},#{estimateScore})")
    void insert(Reservation reservation);

    //2.根据手机号查询预约信息
    @Select("select * from volunteer.reservation where phone=#{phone}")
    Reservation findByPhone(String phone);
}
