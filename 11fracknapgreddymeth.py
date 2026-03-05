class Item:
	def __init__(self,value,weight):
		self.value = value
		self.weight = weight
def fractionalKnapsack(W, arr):
	arr.sort(key=lambda x: (x.value/x.weight),reverse= True)
	for item in arr:
		print(item.value,item.weight, round(item.value/item.weight,3))
	finalvalue = 0.0
	for item in arr:
			if item.weight <= W:
				W -= item.weight
				finalvalue += item.value
			else:
				finalvalue += item.value * W / item.weight
				break
	return finalvalue

#Driver's code
if __name__=="__main__":
	W = 50
	arr = [Item(60,10),Item(100,20),Item(120,30)]
	print("Knapsack Capacity:", W)
	print("Maximum Profit:",fractionalKnapsack(W,arr))
