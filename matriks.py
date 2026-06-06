import copy

# --- FUNGSI OPERASI MATRIKS (Sama seperti sebelumnya) ---
def print_matrix(mat, title="Matrix:"):
    print(f"\n--- {title} ---")
    for row in mat:
        print("\t".join(map(str, row)))
    print("-" * 15)

def sort_row_wise(mat):
    for row in mat: row.sort()
    return mat

def sort_col_wise(mat):
    rows, cols = len(mat), len(mat[0])
    for j in range(cols):
        col = sorted([mat[i][j] for i in range(rows)])
        for i in range(rows): mat[i][j] = col[i]
    return mat

def rotate_cw_1(mat):
    rows, cols = len(mat), len(mat[0])
    top, bottom, left, right = 0, rows - 1, 0, cols - 1
    while left < right and top < bottom:
        prev = mat[top + 1][left]
        for i in range(left, right + 1):
            curr = mat[top][i]; mat[top][i] = prev; prev = curr
        top += 1
        for i in range(top, bottom + 1):
            curr = mat[i][right]; mat[i][right] = prev; prev = curr
        right -= 1
        for i in range(right, left - 1, -1):
            curr = mat[bottom][i]; mat[bottom][i] = prev; prev = curr
        bottom -= 1
        for i in range(bottom, top - 1, -1):
            curr = mat[i][left]; mat[i][left] = prev; prev = curr
        left += 1
    return mat

def rotate_ccw_1(mat):
    rows, cols = len(mat), len(mat[0])
    top, bottom, left, right = 0, rows - 1, 0, cols - 1
    while left < right and top < bottom:
        prev = mat[top][left + 1]
        for i in range(top, bottom + 1):
            curr = mat[i][left]; mat[i][left] = prev; prev = curr
        left += 1
        for i in range(left, right + 1):
            curr = mat[bottom][i]; mat[bottom][i] = prev; prev = curr
        bottom -= 1
        for i in range(bottom, top - 1, -1):
            curr = mat[i][right]; mat[i][right] = prev; prev = curr
        right -= 1
        for i in range(right, left - 1, -1):
            curr = mat[top][i]; mat[top][i] = prev; prev = curr
        top += 1
    return mat

def transpose(mat):
    rows, cols = len(mat), len(mat[0])
    temp = [[mat[j][i] for j in range(rows)] for i in range(cols)]
    mat.clear()
    mat.extend(temp)
    return mat

def rotate_90(mat):
    transpose(mat)
    for row in mat: row.reverse()
    return mat

def rotate_180(mat):
    rotate_90(mat)
    rotate_90(mat)
    return mat

def row_wise_traversal(mat):
    res = [str(val) for row in mat for val in row]
    print("\nRow-wise:\n" + " ".join(res))

def col_wise_traversal(mat):
    res = [str(mat[i][j]) for j in range(len(mat[0])) for i in range(len(mat))]
    print("\nColumn-wise:\n" + " ".join(res))

def spiral_print(mat):
    rows, cols = len(mat), len(mat[0])
    top, bottom, left, right = 0, rows - 1, 0, cols - 1
    res = []
    while top <= bottom and left <= right:
        for i in range(left, right + 1): res.append(str(mat[top][i]))
        top += 1
        for i in range(top, bottom + 1): res.append(str(mat[i][right]))
        right -= 1
        if top <= bottom:
            for i in range(right, left - 1, -1): res.append(str(mat[bottom][i]))
            bottom -= 1
        if left <= right:
            for i in range(bottom, top - 1, -1): res.append(str(mat[i][left]))
            left += 1
    print("\nSpiral Form:\n" + " ".join(res))

# --- LOGIKA MENU UTAMA DAN SUB-MENU ---
def main():
    original_matrix = [
        [9, 2, 8, 4],
        [5, 1, 7, 3],
        [6, 4, 2, 9],
        [1, 8, 5, 6]
    ]
    matrix = copy.deepcopy(original_matrix)

    while True:
        print("\n=== MAIN MENU ===")
        print("1. Sort")
        print("2. Rotate")
        print("3. Traversal")
        print("4. Print matrix in spiral form")
        print("5. Transpose matrix")
        print("6. Quit")
        print("0. Reset Matrix to Original")
        
        choice = input("Pilih menu (0-6): ").strip()
        
        if choice == '6':
            print("Keluar dari program. Dadah!")
            break
        elif choice == '0':
            matrix = copy.deepcopy(original_matrix)
            print_matrix(matrix, "Reset Matrix")
            
        elif choice == '1':
            while True:
                print("\n--- Sub-menu: SORT ---")
                print("a. Sort row-wise")
                print("b. Sort column-wise")
                print("0. Kembali ke Main Menu")
                sub = input("Pilih sub-menu: ").strip().lower()
                if sub == 'a':
                    print_matrix(sort_row_wise(matrix), "Sorted Row-wise"); break
                elif sub == 'b':
                    print_matrix(sort_col_wise(matrix), "Sorted Column-wise"); break
                elif sub == '0':
                    break
                else: print("Pilihan tidak valid.")
                
        elif choice == '2':
            while True:
                print("\n--- Sub-menu: ROTATE ---")
                print("a. Clockwise by 1")
                print("b. Counter-Clockwise by 1")
                print("c. Rotate by 90 degrees")
                print("d. Rotate by 180 degrees")
                print("0. Kembali ke Main Menu")
                sub = input("Pilih sub-menu: ").strip().lower()
                if sub == 'a':
                    print_matrix(rotate_cw_1(matrix), "Rotated Clockwise by 1"); break
                elif sub == 'b':
                    print_matrix(rotate_ccw_1(matrix), "Rotated Counter-Clockwise by 1"); break
                elif sub == 'c':
                    print_matrix(rotate_90(matrix), "Rotated 90 Degrees"); break
                elif sub == 'd':
                    print_matrix(rotate_180(matrix), "Rotated 180 Degrees"); break
                elif sub == '0':
                    break
                else: print("Pilihan tidak valid.")
                
        elif choice == '3':
            while True:
                print("\n--- Sub-menu: TRAVERSAL ---")
                print("a. Row-wise traversal")
                print("b. Column-wise traversal")
                print("0. Kembali ke Main Menu")
                sub = input("Pilih sub-menu: ").strip().lower()
                if sub == 'a':
                    row_wise_traversal(matrix); break
                elif sub == 'b':
                    col_wise_traversal(matrix); break
                elif sub == '0':
                    break
                else: print("Pilihan tidak valid.")
                
        elif choice == '4':
            spiral_print(matrix)
        elif choice == '5':
            print_matrix(transpose(matrix), "Transposed Matrix")
        else:
            print("Pilihan tidak valid, coba lagi.")

if __name__ == "__main__":
    main()