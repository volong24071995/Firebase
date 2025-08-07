#Cách tạo file json firebase:
Vào link: https://console.firebase.google.com/u/0/
Login tài khoản vào

Create project
![img.png](img.png)

Sau khi tạo xong vào setting chọn: Project settings
![img_1.png](img_1.png)

Chọn service account
![img_2.png](img_2.png)

Tại đây sẽ có hướng dẫn config (có thể dùng theo cách này tuỳ mong muốn) và gen lấy file json
![img_3.png](img_3.png)

Bấm gen lấy file về bỏ vào resource 
Thực hiện config như trong code để config tự động tìm file trong resources ko cần phải config path đúng của file
Sử duụng file json chỉ để học hiểu, chạy local
Khi dùng vào dự án đẩy lên git hub thì cần mã hoá base64 và sử dụng config base64
Trang encode
https://www.base64encode.org/

Test api: Done
Post
http://localhost:8080/api/users/1?name="LONGTEST"

Get
http://localhost:8080/api/users/1