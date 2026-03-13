# Variable Data Types
nama = "Kesa"
age = 17
province = "Jawa Barat"
ScorePython = 85.5

# Output
print(nama)
print(age)
print(province)
print(ScorePython)

print("==================================")

# Casting
# a. mengubah tipe data int ke str, float, bool
print("int ke str, float, bool")
age_str = str(age)
age_float = float(age)
age_bool = bool(age)

print (age_str)
print (age_float)
print (age_bool)

print("==================================")

# b. mengubah str ke int, float, bool
print("str ke int, float, bool")
data = "64"
data_int = int(data)
data_float = float(data)
data_bool = bool(data)

print (data_int)
print (data_float)  
print (data_bool)

print("==================================")

# mengubah float ke int, str, bool
print("float ke int, str, bool")
ScorePython_int = int(ScorePython)
ScorePython_str = str(ScorePython)
ScorePython_bool = bool(ScorePython)

print (ScorePython_int)
print (ScorePython_str) 
print (ScorePython_bool)

print("==================================")
# mengubah bool ke int, str, float
print("bool ke int, str, float")
data_bool = True
data_int = int(data_bool)   
data_str = str(data_bool)
data_float = float(data_bool)

print (data_int)
print (data_str)    
print (data_float)