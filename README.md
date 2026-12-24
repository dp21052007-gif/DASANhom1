# LỚP 1
# Bản đồ tìm đường (Đề tài 3)
# NHÓM : 1
# ĐỀ TÀI: BẢN ĐỒ TÌM ĐƯỜNG - ĐỒ THỊ THUẬT TOÁN DIJKSTRA
# THÀNH VIÊN THAM GIA:
  1.Nguyễn Hoàng Minh - 25133044
  2.Phạm Hoàng Duy - 25133015
  3.Phạm Hoàng Dương - 25133016
  4.Trần Hồng Quân - 25133058
  5.Nguyễn Duy Thanh - 25133063
## Yêu cầu
- JDK 17 trở lên (đã kiểm thử với JDK 21).
- Python 3 (dùng để chạy gen_map.py sinh 4 bộ dữ liệu đo thực nghiệm map_1000.csv ... map_1000000.csv).

## Biên dịch và chạy
```
# 1. Biên dịch toàn bộ mã nguồn Java
javac -encoding UTF-8 *.java

# 2. Chạy chương trình chính (Giao diện dòng lệnh 7 chức năng)

# 3. Chạy kiểm thử đơn vị cho Hàng đợi mảng vòng (IntQueue)

# 4. Sinh dữ liệu và chạy đo thực nghiệm Dijkstra (xuất results.csv)python gen_map.pyjava BenchMark
```

## Định dạng file bản đồ (UTF-8)
- Dòng trống, dòng bắt đầu bằng # và ký tự BOM (\uFEFF) đầu file được tự động bỏ qua.
- Các cột ngăn cách nhau bằng dấu phẩy (,): `TenA,TenB,do_dai` (đường hai chiều, do_dai là số thực hữu hạn >=0, đơn vị km).

- `Tên A` đứng riêng : kha báo địa điểm không có đường nối.

- Các dòng vi phạm (thiếu/dư 3 cột, thiếu tên, khoảng cách không phải số hoặc âm, cạnh khuyên, đường lặp) in cảnh báo ra màn hình và bỏ qua an toàn, không làm dừng chương trình.

- Tên địa điểm được chuẩn hóa (cắt khoảng trắng dư, không phân biệt hoa/thường)

## Chức năng
1. Đọc bản đồ từ file
2. Thêm / cập nhật đoạn đường: Nhập 2 điểm và khoảng cách >=0
3. Xóa đoạn đường: Gỡ đường hai chiều giữa 2 địa điểm
4. Tìm đường ngắn nhất theo km (Dijkstra)
5. Tìm đường ít chặng nhất (BFS)
6. Tìm đường qua điểm bắt buộc (s -> m -> t)
7. Hiển thị bản đồ hiện tại: Liệt kê từng địa điểm kèm các điểm nối trực tiếp và số km 
8. Thoát chương trình.


## Cấu trúc mã nguồn
- `Graph.java`: đồ thị bằng danh sách kề tự cài đặt, đọc và ghi file, HashMap chỉ dùng để ánh xạ tên sang chỉ số.
- `MinHeap.java`: min-heap tự cài đặt (insert, extractMin, minKey).
- `IntQueue.java`&`TestQueue`: hàng đợi tự cài đặt cho BFS,kèm file thử độc lập.
- `PathFinder.java`: Dijkstra (lazy deletion), BFS, đường qua điểm bắt buộc.
- `Main.java`: Giao diện dòng lệnh tương tác 7 chức năng kèm kiểm tra nhập liệu.
- `Benchmark.java`: so sánh heap tự viết, PriorityQueue và mảng O(V²).
- `gen_map.py`: Sinh 4 đồ thị liên thông thưa
- `.gitignore`: Loại trừ các file biên dịch *.class, file log và file tạm.


## Giới hạn đã biết
- Đường qua điểm bắt buộc ghép hai đoạn Dijkstra, nên có thể đi lại một đoạn (quay đầu). Đây là hành vi đúng theo cách làm đã chọn, nhưng nên nêu trong báo cáo.
- Dijkstra chỉ đúng khi mọi trọng số không âm.
- Bản đồ mẫu là dữ liệu tự sinh để minh họa, không phải khoảng cách thực.

## Khai báo sử dụng AI
- Nhóm sử dụng công cụ AI (Gemini) để hỗ trợ giải thích lý thuyết, rà soát lỗi logic/khớp chữ ký hàm giữa các module và gợi ý ý tưởng. Toàn bộ mã nguồn trên GitHub, 5 file CSV test lỗi, kết quả chạy BenchMark đến 1.000.000 đỉnh và nội dung báo cáo/slide đều do nhóm tự thực hiện, kiểm chứng và chịu hoàn toàn trách nhiệm.
