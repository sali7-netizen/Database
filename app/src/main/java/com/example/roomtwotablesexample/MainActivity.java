package com.example.roomtwotablesexample;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextEmail;
    private Button buttonAdd;
    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط العناصر
        editTextName = findViewById(R.id.editTextStudentName);
        editTextEmail = findViewById(R.id.editTextStudentEmail);
        buttonAdd = findViewById(R.id.buttonAddStudent);
        recyclerView = findViewById(R.id.recyclerViewStudents);

        // إعداد RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // فتح قاعدة البيانات
        db = AppDatabase.getInstance(this);

        // تحميل الطلاب من القاعدة
        loadStudents();

        // زر الإضافة
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editTextName.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();

                if(!name.isEmpty() && !email.isEmpty()){
                    StudentEntity student = new StudentEntity(name, email);
                    db.studentDao().insert(student);

                    editTextName.setText("");
                    editTextEmail.setText("");
                    loadStudents();
                }
            }
        });
    }

    private void loadStudents() {
        List<StudentEntity> students = db.studentDao().getAllStudents();
        adapter = new StudentAdapter(students);
        recyclerView.setAdapter(adapter);
    }
}
