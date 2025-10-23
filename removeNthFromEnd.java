/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        if(!head)return head;
       // if(head->next==NULL && n==1)return {}; 
        
        //used dummy value approach 
        ListNode* dummy=new ListNode(-1);
        dummy->next=head;
        ListNode* fast=dummy;
        ListNode* slow=dummy;
        
        for(int i=0;i<n;i++){
            fast=fast->next; 
            //maintain a difference of n nodes btw fast and slow         
        }
        
        while( fast->next!=NULL){
            //when fast is standing at the last node then next element of slow is to be remove
            slow=slow->next;
            fast=fast->next;
        }
        slow->next=slow->next->next;//technique to remove slow next
        return dummy->next;
    }
};
