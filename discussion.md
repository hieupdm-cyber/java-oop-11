Câu 1: Tại sao Overloading xảy ra ở Compile-time, còn Overriding xảy ra ở Run-time?

Overloading xảy ra ở Compile-time vì Java dựa vào tên phương thức và danh sách tham số để xác định phương thức nào phù hợp ngay khi biên dịch. Còn Overriding xảy ra ở Run-time vì JVM sẽ dựa vào kiểu đối tượng thực tế được khởi tạo để quyết định gọi phương thức của class nào.

Trong code của em, addVoucher() có hai phiên bản nên Compiler xác định phương thức dựa vào tham số truyền vào. Còn calculateFee() được ghi đè ở StandardOrder và ExpressOrder, nên JVM sẽ gọi đúng phương thức tương ứng với từng đối tượng.

Câu 2: Overloading dựa vào những yếu tố nào của Method Signature? Kiểu trả về có được tính không?

Overloading dựa vào tên phương thức và danh sách tham số, bao gồm số lượng, kiểu dữ liệu và thứ tự tham số.

Kiểu trả về không được tính để phân biệt Overloading. Vì vậy, nếu hai phương thức chỉ khác kiểu trả về nhưng có cùng tên và cùng danh sách tham số thì Java sẽ báo lỗi.

Trong code của em, hai phương thức addVoucher() khác nhau về số lượng tham số nên Java có thể phân biệt được.

Câu 3: Nếu phương thức calculateFee() trong class cha được khai báo là private thì class con có Override được không? Tại sao?

Không. Vì phương thức private chỉ có thể được truy cập bên trong class khai báo nó. Class con không kế thừa phương thức private, do đó không thể Override phương thức này.

Nếu class con tạo một phương thức cùng tên calculateFee() thì đó là một phương thức riêng, không phải Overriding.

