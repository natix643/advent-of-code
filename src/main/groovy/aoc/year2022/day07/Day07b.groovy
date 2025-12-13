package aoc.year2022.day07

import aoc.year2022.Input

testInput = '''
$ cd /
$ ls
dir a
14848514 b.txt
8504156 c.dat
dir d
$ cd a
$ ls
dir e
29116 f
2557 g
62596 h.lst
$ cd e
$ ls
584 i
$ cd ..
$ cd ..
$ cd d
$ ls
4060174 j
8033020 d.log
5626152 d.ext
7214296 k
'''.readLines().findAll()

input = Input.day07

fileSystem = new FileSystem()
console = new Console(
        fileSystem: fileSystem,
        commands: new ArrayDeque(input)
)
console.run()
//fileSystem.print()

TOTAL_SPACE = 70_000_000
NEEDED_SPACE = 30_000_000

dirs = fileSystem.list()
        .findAll { it instanceof Dir }

usedSpace = fileSystem.root.size
freeSpace = TOTAL_SPACE - usedSpace

toDelete = dirs.sort { it.size }
        .find { freeSpace + it.size > NEEDED_SPACE }

result = toDelete.size

assert result == 3842121
println result
