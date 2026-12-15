
int a;
int b;
int c;
int i;
int j;
int result;
boolean flag;

a = 10;
b = 3;
c = 25;

print(a);
print(b);
print(c);

print(a + b);
print(a - b);
print(a * b);
print(a / b);

print(a + b * 2);
print((a + b) * 2);
print((a - b) / 7);
print(a + b - 2);

c = 100;
print(c);

c = c + 10;
print(c);

c = c - 20;
print(c);

if (a > b) {
    print(501);
} else {
    print(502);
}

if (a < b) {
    print(601);
} else {
    print(602);
}

if (a == 10) {
    print(701);
} else {
    print(702);
}

if (a != b) {
    print(801);
} else {
    print(802);
}

flag = true;

if (flag) {
    print(901);
} else {
    print(902);
}

flag = false;

if (flag) {
    print(903);
} else {
    print(904);
}

if (a > 5) {
    if (b < 5) {
        print(1001);
    } else {
        print(1002);
    }
} else {
    print(1003);
}

i = 0;

while (i < 3) {
    print(i);
    i = i + 1;
}

i = 1;
result = 0;

while (i < 6) {
    result = result + i;
    i = i + 1;
}

print(result);

i = 1;

while (i < 3) {
    j = 1;

    while (j < 3) {
        print(i * 10 + j);
        j = j + 1;
    }

    i = i + 1;
}

i = 1;

while (i < 5) {
    if (i < 3) {
        print(1401);
    } else {
        print(1402);
    }

    i = i + 1;
}

if (a == 10) {
    i = 1;

    while (i < 4) {
        print(i * 10);
        i = i + 1;
    }
} else {
    print(1501);
}

a = 5;
b = 10;
c = 15;

result = a + b * c - 5;

print(result);

if (a > 3) {
    print(1701);
} else {
    print(1702);
}

if (b == 10) {
    print(1703);
} else {
    print(1704);
}

if (c != 15) {
    print(1705);
} else {
    print(1706);
}