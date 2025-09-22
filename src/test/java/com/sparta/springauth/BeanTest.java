package com.sparta.springauth;

import com.sparta.springauth.food.Food;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Primary;

@SpringBootTest
@Primary
public class BeanTest {

    /*
    //Autowired는 기본적으로 Type으로 Bean 을 찾는데, 찾지 못할 경우 이름으로 찾는다(pizza)
    @Autowired
    Food pizza;

    @Autowired
    Food chicken;
    */

    @Autowired
    @Qualifier("pizza")
    Food food;

    // 범용적으로 사용되는 bean 객체에는 @Primary, 지엽적 사용에는 @Qualifier 사용
    // 우선순위는 @Qualifier가 더 높다 (좁은 범위)


    @Test
    @DisplayName("테스트")
    void test1(){
        food.eat();
    }




}
