# Mini Library App

Ứng dụng Android quản lý mượn sách, viết bằng Java cho bài giữa kỳ môn Lập trình Android. Ứng dụng có sẵn danh mục sách mẫu và lưu trạng thái sách cùng lịch sử mượn bằng SQLite trên thiết bị.

## Tính năng

- Xem danh sách sách và mở trang chi tiết để xem tác giả, thể loại, năm xuất bản, số trang và trạng thái.
- Mượn sách trong 14 ngày và trả sách từ màn hình chi tiết.
- Xem lịch sử mượn, số ngày còn lại và trạng thái quá hạn. Mỗi lần gia hạn cộng thêm 7 ngày.

## Chạy trong Android Studio

Dự án dùng Android SDK Platform 34. Thiết bị hoặc máy ảo cần chạy Android API 26 trở lên. Dùng JDK 17 với Gradle Wrapper 8.13. [Tài liệu tương thích của Android Gradle Plugin 8.13](https://developer.android.com/build/releases/agp-8-13-0-release-notes)

1. Chọn **File → Open** và mở thư mục có `settings.gradle.kts`.
2. Chờ Gradle Sync hoàn tất, rồi chọn máy ảo hoặc thiết bị Android.
3. Chạy cấu hình `app`. Chọn một cuốn sách để thử mượn, rồi mở **View History** để xem hạn trả hoặc gia hạn.

Để build APK debug từ PowerShell, dùng JDK 17 và chạy lệnh dưới đây trong thư mục dự án.

```powershell
.\gradlew.bat :app:assembleDebug
```

## Cấu trúc

| Thành phần | Vai trò |
| --- | --- |
| `MainActivity.java` | Danh sách sách và lối vào màn hình lịch sử. |
| `BookDetailActivity.java` | Chi tiết sách và thao tác mượn hoặc trả. |
| `BorrowingHistoryActivity.java` | Danh sách các lượt mượn. Nút gia hạn do `BorrowingHistoryAdapter.java` xử lý. |
| `database/Database.java` | Khởi tạo SQLite, thêm sách mẫu và lưu trạng thái mượn. |
