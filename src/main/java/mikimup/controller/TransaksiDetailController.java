/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mikimup.controller;

import mikimup.database.Database;
import mikimup.model.Transaction;
import mikimup.model.TransactionDetail;
import mikimup.database.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author USER
 */
public class TransaksiDetailController {

    private final TransaksiController transaksiController;

    public TransaksiDetailController() {
        this.transaksiController = new TransaksiController();
    }

    public List<TransactionDetail> getDetailByTransactionId(int idTransaction) {
        return transaksiController.getDetailByTransactionId(idTransaction);
    }
}
