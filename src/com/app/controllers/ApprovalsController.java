package com.app.controllers;

import com.app.models.Request;
import com.app.screens.ApprovalsFrame;
import com.app.services.RequestService;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ApprovalsController {

    private final ApprovalsFrame view;
    private final RequestService requestService;

    public ApprovalsController(ApprovalsFrame view) {
        this.view = view;
        this.requestService = new RequestService();
        initController();
    }

    private void initController() {
        loadData();

        JButton btnApprove = UIUtils.getComponent(view, "btnApprove", JButton.class);
        JButton btnReject = UIUtils.getComponent(view, "btnReject", JButton.class);

        if (btnApprove != null) btnApprove.addActionListener(e -> updateStatus("Approved"));
        if (btnReject != null) btnReject.addActionListener(e -> updateStatus("Rejected"));
    }

    private void loadData() {
        JTable tblApprovals = UIUtils.getComponent(view, "tblApprovals", JTable.class);
        if (tblApprovals == null) return;

        DefaultTableModel model = (DefaultTableModel) tblApprovals.getModel();
        model.setRowCount(0);

        List<Request> requests = requestService.getPendingRequests();
        for (Request req : requests) {
            model.addRow(new Object[]{
                req.getId(),
                req.getItemModel(),
                req.getReason(),
                req.getStatus()
            });
        }
    }

    private void updateStatus(String status) {
        JTable tblApprovals = UIUtils.getComponent(view, "tblApprovals", JTable.class);
        if (tblApprovals == null) return;

        int row = tblApprovals.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a request first.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int reqId = Integer.parseInt(tblApprovals.getValueAt(row, 0).toString());
        boolean success = requestService.updateRequestStatus(reqId, status);

        if (success) {
            JOptionPane.showMessageDialog(view, "Request " + status + " successfully!");
            loadData();
        } else {
            JOptionPane.showMessageDialog(view, "Failed to update request.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
