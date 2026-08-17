package com.example.helloandroid; // Lưu ý: Tên package này phải giữ nguyên giống máy của bạn

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Khai báo các biến tương ứng với các thành phần trên giao diện
    EditText edtA, edtB, edtKetQua;
    Button btnTinhTong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Ánh xạ (tìm kiếm) các thành phần từ giao diện XML sang Java
        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtKetQua = findViewById(R.id.edtKetQua);
        btnTinhTong = findViewById(R.id.btnTinhTong);

        // 3. Cài đặt sự kiện khi bấm nút Tính Tổng
        btnTinhTong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lấy chữ người dùng nhập vào
                String chuoiA = edtA.getText().toString();
                String chuoiB = edtB.getText().toString();

                // Kiểm tra xem người dùng đã nhập đủ chưa để tránh lỗi sập app
                if (chuoiA.isEmpty() || chuoiB.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập đủ cả a và b!", Toast.LENGTH_SHORT).show();
                } else {
                    // Ép kiểu chuỗi thành số thực (để tính được cả số thập phân)
                    double soA = Double.parseDouble(chuoiA);
                    double soB = Double.parseDouble(chuoiB);

                    // Tính tổng
                    double tong = soA + soB;

                    // Hiển thị kết quả ra màn hình
                    edtKetQua.setText(String.valueOf(tong));
                }
            }
        });
    }
}