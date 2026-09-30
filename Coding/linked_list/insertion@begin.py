class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList:
    def __init__(self):
        self.head = None

    def insert_at_beginning(self, data):
        new_node = Node(data)
        new_node.next = self.head
        self.head = new_node

    def display(self):
        current = self.head
        elements = []
        while current:
            elements.append(str(current.data))
            current = current.next
        print("Current List:", " -> ".join(elements) if elements else "Empty")

# --- Interactive User Input Loop ---
ll = LinkedList()
print("--- Insert at Beginning Test ---")
print("Enter numbers to add to the front. Type 'exit' to stop.")

while True:
    user_input = input("Enter data: ").strip()
    if user_input.lower() == 'exit':
        break
    
    try:
        val = int(user_input)
        ll.insert_at_beginning(val)
        ll.display()
    except ValueError:
        print("Please enter a valid integer.")
