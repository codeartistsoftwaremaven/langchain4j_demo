package com.itheima.consultant2;

import com.itheima.consultant2.pojo.Reservation;
import com.itheima.consultant2.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class ReservationServiceTest {

    @Autowired
    private ReservationService reservationService;

    //测试添加
    @Test
    void tetsInsert(){
        Reservation reservation = new Reservation(null, "小王", "男", "13800000001", LocalDateTime.now(), "上海", 580);
        reservationService.insert(reservation);
    }

    //测试查询
    @Test
    void testFindByPhone(){
        Reservation reservation = reservationService.findByPhone("13800000001");
        System.out.println(reservation);
    }
}
