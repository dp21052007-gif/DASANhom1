import random

SIZES = [1000, 10000, 100000, 1000000]   # so dinh
DEG = 4                                  # so duong = 4 * so dinh (do thua co dinh)
SEED = 42                                # seed co dinh

def gen_map(n):
    random.seed(SEED)
    roads = set()   # tap cac cap (u, v) de khong bi trung duong

    # noi dinh i voi 1 dinh truoc no -> do thi lien thong
    for i in range(1, n):
        u = random.randint(0, i - 1)
        roads.add((u, i))

    # them duong ngau nhien cho du so luong
    while len(roads) < DEG * n:
        u = random.randint(0, n - 1)
        v = random.randint(0, n - 1)
        if u < v:
            roads.add((u, v))

    file_name = "map_" + str(n) + ".csv"
    with open(file_name, "w") as f:
        for u, v in sorted(roads):
            km = random.randint(1, 1000)
            f.write("v" + str(u) + ",v" + str(v) + "," + str(km) + "\n")
    print("Da tao", file_name)


for n in SIZES:
    gen_map(n)