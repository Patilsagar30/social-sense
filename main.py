import turtle as t
import random
import time

# Set up the screen
sc = t.Screen()
sc.title("Snake Game")
sc.bgcolor("black")
sc.setup(width=600, height=600)
sc.tracer(0)

# Snake head
h = t.Turtle()
h.shape("square")
h.color("white")
h.penup()
h.goto(0, 0)
h.direction = "Stop"

# Food
f = t.Turtle()
f.shape("circle")
f.color("red")
f.penup()
f.goto(0, 100)

segments = []
score = 0
delay = 0.1

# Functions for movement
def go_up():
    if h.direction != "down": h.direction = "up"
def go_down():
    if h.direction != "up": h.direction = "down"
def go_left():
    if h.direction != "right": h.direction = "left"
def go_right():
    if h.direction != "left": h.direction = "right"

def move():
    if h.direction == "up":
        y = h.ycor()
        h.sety(y + 20)
    if h.direction == "down":
        y = h.ycor()
        h.sety(y - 20)
    if h.direction == "left":
        x = h.xcor()
        h.setx(x - 20)
    if h.direction == "right":
        x = h.xcor()
        h.setx(x + 20)

# Keyboard bindings
sc.listen()
sc.onkeypress(go_up, "w")
sc.onkeypress(go_down, "s")
sc.onkeypress(go_left, "a")
sc.onkeypress(go_right, "d")

# Main game loop
while True:
    sc.update()
    
    # Check collision with wall
    if h.xcor()>290 or h.xcor()<-290 or h.ycor()>290 or h.ycor()<-290:
        time.sleep(1)
        h.goto(0,0)
        h.direction = "Stop"
        for segment in segments:
            segment.goto(1000, 1000)
        segments.clear()
        score = 0
        delay = 0.1

    # Check collision with food
    if h.distance(f) < 20:
        x = random.randint(-280, 280)
        y = random.randint(-280, 280)
        f.goto(x, y)
        new_segment = t.Turtle()
        new_segment.shape("square")
        new_segment.color("grey")
        new_segment.penup()
        segments.append(new_segment)
        delay -= 0.001
        score += 10

    # Move segments
    for index in range(len(segments)-1, 0, -1):
        x = segments[index-1].xcor()
        y = segments[index-1].ycor()
        segments[index].goto(x, y)
    if len(segments) > 0:
        x = h.xcor()
        y = h.ycor()
        segments[0].goto(x, y)

    move()
    
    # Check collision with self
    for segment in segments:
        if segment.distance(h) < 20:
            time.sleep(1)
            h.goto(0,0)
            h.direction = "Stop"
            for segment in segments:
                segment.goto(1000, 1000)
            segments.clear()
            score = 0
            delay = 0.1

    time.sleep(delay)

t.mainloop()
