

import View.LoginFrm;

import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            // Làm giao diện đẹp hơn theo hệ điều hành
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Khởi tạo các thành phần theo mô hình MVC
        LoginFrm loginFrm = new LoginFrm();


        // Hiển thị màn hình
        loginFrm.setVisible(true);
    }
}
