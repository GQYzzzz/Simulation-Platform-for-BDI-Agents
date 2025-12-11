# config files
## environment
### Introduction
env.txt contains all the location information except the agent, such as the tree, the factory, and so on.
The first two lines are title (Environment List) and blank, followed by a sequence of positions as in the example below:
#### object_name(x-coordinate,y-coordinate)
* tree(1,5)
* workbench(2,2)
* factory(0,3)


## agent
### Introduction
agent.txt contains properties related to each agent such as location, name, and initial value
The first two lines are title (Agent List) and blank, followed by a sequence of agents as in the example below:
#### agent_name:{Location:(x-coordinate,y-coordinate)},{Have:} 
the input after Have must be blank or something split by ','
* red_agent:{Location:(2,4)},{Have:}
* blue_agent:{Location:(3,3)},{Have:wood}
* yellow_agent:{Location:(3,2)},{Have:wood,bed,iron axe}