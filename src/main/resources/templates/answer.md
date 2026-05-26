Code hiện tại: weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
mà yêu cầu nghiệp vụ là Mỗi kg tiếp theo (hoặc phân số của kg) tính thêm 10.000 VND
=>Điều này có nghĩa:
   1.1kg → tính thêm 1 lần
   1.5kg → tính thêm 1 lần
   2.3kg → tính thêm 2 lần
=> Phải làm tròn lên bằng Math.ceil().

Nhưng code lại dùng:
Math.floor(weightKg - 1)
Math.floor() làm tròn xuống nên bị thiếu phí.


Code hiện tại:
else if (distanceKm < 50) {
distanceFee = distanceKm * 5000;
} else {
distanceFee = distanceKm * 4000;
}


Vấn đề logic

Theo đề bài:
khoảng cách	  Phí
< 10km     	  miễn phí
10km →<50km	  5.000/km
>=50km	      4.000/km
Nhưng code hiện tại tính toàn bộ quãng đường theo 5000 hoặc 4000 không tách phần miễn phí dưới 10km
dẫn tới sai ở các ngưỡng biên