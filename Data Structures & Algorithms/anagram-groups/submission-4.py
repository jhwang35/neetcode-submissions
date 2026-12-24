class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        
        # create an array for the counts of each letter
        # we will use this as a key for the map

        result = defaultdict(list)

        for string in strs:
            count = [0] * 26
            
            for character in string:
                # add to the count for tha character
                count[ord(character) - ord("a")] += 1  
                
            result[tuple(count)].append(string)

        return list(result.values())
    