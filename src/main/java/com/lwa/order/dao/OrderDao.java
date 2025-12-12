package com.lwa.order.dao;


import com.lwa.order.entity.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class OrderDao {

    @Autowired
    private RedisTemplate<String,Object> template;

    private final String KEY ="USER";
    public Orders save(Orders order)
    {
        template.opsForHash().put(KEY,order.getOrderId(),order);
        return order;
    }

    public Orders get(String orderId)
    {
        return (Orders) template.opsForHash().get(orderId,KEY);
    }

    public Map<Object,Object> getAll()
    {
        return template.opsForHash().entries(KEY);
    }

    public void delete(String orderId)
    {
        template.opsForHash().delete(orderId,KEY);
    }
}
