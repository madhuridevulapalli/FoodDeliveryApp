package com.tap.DAO;

import java.util.List;
import com.tap.model.orderitem;

public interface orderitemDAO {

    void addorderitem(orderitem oi);

    orderitem getorderitem(int orderitemId);

    void updateorderitem(orderitem oi);

    void deleteorderitem(int orderitemId);

    List<orderitem> getAllorderitem();
}